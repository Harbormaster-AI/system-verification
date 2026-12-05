
using recruitmentBackend.Service;
using recruitmentBackend.Domain;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Api;

public static class EducationEndpoints
{
    public static IEndpointRouteBuilder MapEducationEndpoints(this IEndpointRouteBuilder app)
    {
        var group = app.MapGroup("/api/education").WithTags("Educations");

        group.MapPost("/create", Create);
        group.MapPost("/get", Get);
        group.MapGet("/getAll", GetAll);
        group.MapPost("/update", Update);
        group.MapPost("/delete", Delete);

        group.MapPut("/assignResume", AssignResume);
        group.MapPut("/unassignResume", UnassignResume);


        return app;
    }

    private static async Task<IResult> Create(
        EducationRequest request,
        IEducationService service,
        CancellationToken cancellationToken)
    {

        var model = mapRequestToEducation(request);

        try
        {
            await service.Create(model, cancellationToken);
        }
        catch (InvalidOperationException ex)
        {
            return Results.BadRequest(new { error = ex.Message });
        }

        return Results.NoContent();
    }

    private static async Task<IResult> Update(
        EducationRequest request,
        IEducationService service,
        CancellationToken cancellationToken)
    {

        var model = mapRequestToEducation(request);

        try
        {
            var updated = await service.Update(model, cancellationToken);
            return updated ? Results.NoContent() : Results.NotFound();
        }
        catch (InvalidOperationException ex)
        {
            return Results.BadRequest(new { error = ex.Message });
        }
    }


    private static async Task<IResult> Get(
        IdentifierRequest identifier,
        IEducationService service,
        CancellationToken cancellationToken)
    {

        var education = await service.Get(identifier, cancellationToken);
        return education is null ? Results.NotFound() : Results.Ok(education);
    }


    private static async Task<IResult> GetAll(
        IEducationService service,
        CancellationToken cancellationToken)
    {

        var all = await service.GetAll(cancellationToken);
        return Results.Ok(all.Select(EducationResponse.FromModel));
    }

    private static async Task<IResult> Delete(
        IdentifierRequest identifier,
        IEducationService service,
        CancellationToken cancellationToken)
    {
        var deleted = await service.Delete(identifier, cancellationToken);
        return deleted ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> AssignResume(
        AssociationRequest request,
        IEducationService service,
        CancellationToken cancellationToken)
    {
        var assigned = await service.AssignResume(request, cancellationToken);
        return assigned ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> UnassignResume(
    AssociationRequest request,
    IEducationService service,
    CancellationToken cancellationToken)
    {
        var unassigned = await service.UnassignResume(request, cancellationToken);
        return unassigned ? Results.NoContent() : Results.NotFound();
    }


    private static Education mapRequestToEducation(EducationRequest request)
    {
        var model = new Education
        {
            Id = request.Id,
            SchoolName = request.SchoolName,
            FieldOfStudy = request.FieldOfStudy,
            GraduationDate = request.GraduationDate,
            Degree = request.Degree,
        };
        return model;
    }

}
