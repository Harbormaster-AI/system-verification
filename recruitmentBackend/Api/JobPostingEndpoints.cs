
using recruitmentBackend.Service;
using recruitmentBackend.Domain;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Api;

public static class JobPostingEndpoints
{
    public static IEndpointRouteBuilder MapJobPostingEndpoints(this IEndpointRouteBuilder app)
    {
        var group = app.MapGroup("/api/jobPosting").WithTags("JobPostings");

        group.MapPost("/create", Create);
        group.MapPost("/get", Get);
        group.MapGet("/getAll", GetAll);
        group.MapPost("/update", Update);
        group.MapPost("/delete", Delete);

        group.MapPut("/assignRequisition", AssignRequisition);
        group.MapPut("/unassignRequisition", UnassignRequisition);

        group.MapPut("/addToChannels", AddToChannels);
        group.MapPut("/removeFromChannels", RemoveFromChannels);

        group.MapPut("/addToApplications", AddToApplications);
        group.MapPut("/removeFromApplications", RemoveFromApplications);


        return app;
    }

    private static async Task<IResult> Create(
        JobPostingRequest request,
        IJobPostingService service,
        CancellationToken cancellationToken)
    {

        var model = mapRequestToJobPosting(request);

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
        JobPostingRequest request,
        IJobPostingService service,
        CancellationToken cancellationToken)
    {

        var model = mapRequestToJobPosting(request);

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
        IJobPostingService service,
        CancellationToken cancellationToken)
    {

        var jobPosting = await service.Get(identifier, cancellationToken);
        return jobPosting is null ? Results.NotFound() : Results.Ok(jobPosting);
    }


    private static async Task<IResult> GetAll(
        IJobPostingService service,
        CancellationToken cancellationToken)
    {

        var all = await service.GetAll(cancellationToken);
        return Results.Ok(all.Select(JobPostingResponse.FromModel));
    }

    private static async Task<IResult> Delete(
        IdentifierRequest identifier,
        IJobPostingService service,
        CancellationToken cancellationToken)
    {
        var deleted = await service.Delete(identifier, cancellationToken);
        return deleted ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> AssignRequisition(
        AssociationRequest request,
        IJobPostingService service,
        CancellationToken cancellationToken)
    {
        var assigned = await service.AssignRequisition(request, cancellationToken);
        return assigned ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> UnassignRequisition(
    AssociationRequest request,
    IJobPostingService service,
    CancellationToken cancellationToken)
    {
        var unassigned = await service.UnassignRequisition(request, cancellationToken);
        return unassigned ? Results.NoContent() : Results.NotFound();
    }


    private static async Task<IResult> AddToChannels(
        MultipleAssociationRequest request,
        IJobPostingService service,
        CancellationToken cancellationToken)
    {
        var addTo = await service.AddToChannels(request, cancellationToken);
        return addTo ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> RemoveFromChannels(
        MultipleAssociationRequest request,
        IJobPostingService service,
        CancellationToken cancellationToken)
    {
        var removeFrom = await service.RemoveFromChannels(request, cancellationToken);
        return removeFrom ? Results.NoContent() : Results.NotFound();
    }
    private static async Task<IResult> AddToApplications(
        MultipleAssociationRequest request,
        IJobPostingService service,
        CancellationToken cancellationToken)
    {
        var addTo = await service.AddToApplications(request, cancellationToken);
        return addTo ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> RemoveFromApplications(
        MultipleAssociationRequest request,
        IJobPostingService service,
        CancellationToken cancellationToken)
    {
        var removeFrom = await service.RemoveFromApplications(request, cancellationToken);
        return removeFrom ? Results.NoContent() : Results.NotFound();
    }
    private static JobPosting mapRequestToJobPosting(JobPostingRequest request)
    {
        var model = new JobPosting
        {
            Id = request.Id,
            PostingId = request.PostingId,
            Title = request.Title,
            Description = request.Description,
            ExternalUrl = request.ExternalUrl,
            PostedDate = request.PostedDate,
            ClosedDate = request.ClosedDate,
            Status = request.Status,
        };
        return model;
    }

}
