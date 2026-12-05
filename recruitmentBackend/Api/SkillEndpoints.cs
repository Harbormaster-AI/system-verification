
using recruitmentBackend.Service;
using recruitmentBackend.Domain;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Api;

public static class SkillEndpoints
{
    public static IEndpointRouteBuilder MapSkillEndpoints(this IEndpointRouteBuilder app)
    {
        var group = app.MapGroup("/api/skill").WithTags("Skills");

        group.MapPost("/create", Create);
        group.MapPost("/get", Get);
        group.MapGet("/getAll", GetAll);
        group.MapPost("/update", Update);
        group.MapPost("/delete", Delete);


        group.MapPut("/addToResumes", AddToResumes);
        group.MapPut("/removeFromResumes", RemoveFromResumes);


        return app;
    }

    private static async Task<IResult> Create(
        SkillRequest request,
        ISkillService service,
        CancellationToken cancellationToken)
    {

        var model = mapRequestToSkill(request);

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
        SkillRequest request,
        ISkillService service,
        CancellationToken cancellationToken)
    {

        var model = mapRequestToSkill(request);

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
        ISkillService service,
        CancellationToken cancellationToken)
    {

        var skill = await service.Get(identifier, cancellationToken);
        return skill is null ? Results.NotFound() : Results.Ok(skill);
    }


    private static async Task<IResult> GetAll(
        ISkillService service,
        CancellationToken cancellationToken)
    {

        var all = await service.GetAll(cancellationToken);
        return Results.Ok(all.Select(SkillResponse.FromModel));
    }

    private static async Task<IResult> Delete(
        IdentifierRequest identifier,
        ISkillService service,
        CancellationToken cancellationToken)
    {
        var deleted = await service.Delete(identifier, cancellationToken);
        return deleted ? Results.NoContent() : Results.NotFound();
    }


    private static async Task<IResult> AddToResumes(
        MultipleAssociationRequest request,
        ISkillService service,
        CancellationToken cancellationToken)
    {
        var addTo = await service.AddToResumes(request, cancellationToken);
        return addTo ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> RemoveFromResumes(
        MultipleAssociationRequest request,
        ISkillService service,
        CancellationToken cancellationToken)
    {
        var removeFrom = await service.RemoveFromResumes(request, cancellationToken);
        return removeFrom ? Results.NoContent() : Results.NotFound();
    }
    private static Skill mapRequestToSkill(SkillRequest request)
    {
        var model = new Skill
        {
            Id = request.Id,
            Name = request.Name,
            Category = request.Category,
        };
        return model;
    }

}
